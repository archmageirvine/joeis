package irvine.oeis.a246;

import irvine.math.z.Z;
import irvine.oeis.a055.A055396;
import irvine.oeis.transform.PrimeShiftPermutation;

/**
 * A246274 Inverse of A246273 considered as a permutation of natural numbers.
 * @author Gregory Morse
 */
public class A246274 extends PrimeShiftPermutation {

  private static final A246277 COLUMN = new A246277();
  private static final A055396 ROW = new A055396();

  /** Construct the sequence. */
  public A246274() {
    super(n -> {
      final Z m = n.add(1);
      final Z x = COLUMN.a(m);
      final Z d = x.add(ROW.a(m)).subtract(2);
      return d.multiply(d.add(1)).divide2().add(x);
    });
  }
}
