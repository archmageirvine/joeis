package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A209382 T(n,k) = 1/4 the number of (n+1) X (k+1) 0..2 arrays with every 2 X 2 subblock having distinct edge sums.
 * @author Gregory Morse
 */
public class A209382 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A209382() {
    super(1, 1, 1, -1);
    hasRAM(true);
  }

  // Distinct edge sums require unequal diagonal gaps 1 and 2, hence one 1
  // per block. Adjacent row pairs have alternating column totals 0 and 1.
  // If their phases differ, the shared row is empty of ones and alternate
  // rows are active. Otherwise the same description holds for columns.
  private Z stripes(final int height, final int width, final boolean omitConstant) {
    final int even = width / 2;
    final int odd = width - even;
    Z total = Z.ZERO;
    for (int first = 0; first < 2; ++first) {
      final int active = (height - first + 1) / 2;
      final int last = 1 - ((height - first) & 1);
      // The 0 and 2 on each intact diagonal must be opposite. An active
      // row and its diagonal neighbors form one connected component.
      // Equal phases join components and leave the unused parity of the
      // intervening row free. A phase change starts a new component.
      Z a = Z.TWO.shiftLeft(first * even);
      Z b = Z.TWO.shiftLeft(first * odd);
      for (int j = 1; j < active; ++j) {
        final Z next = a.shiftLeft(even).add(b.multiply2());
        b = b.shiftLeft(odd).add(a.multiply2());
        a = next;
      }
      total = total.add(a.shiftLeft(last * even)).add(b.shiftLeft(last * odd));
      if (omitConstant) {
        // The four constant-phase masks occur in both orientations.
        total = total.subtract(Z.TWO.shiftLeft((height - active) * even))
          .subtract(Z.TWO.shiftLeft((height - active) * odd));
      }
    }
    return total;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return stripes(n + 1, k + 1, false).add(stripes(k + 1, n + 1, true)).shiftRight(2);
  }
}
