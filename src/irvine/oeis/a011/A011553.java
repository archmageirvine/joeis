package irvine.oeis.a011;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A011553 Number of standard Young tableaux of type (n,n,n) whose (2,1) entry is odd.
 * @author Gregory Morse
 */
public class A011553 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    // If (2,1) contains r+1, the first r entries occupy the top row.
    // Rotating the remaining cells and reversing the labels leaves
    // shape (n,n-1,n-r). Apply the hook-length formula.
    Z sum = Z.ZERO;
    for (int r = 2; r <= mN; r += 2) {
      sum = sum.add(Functions.FACTORIAL.z(3L * mN - r - 1).divide(Functions.FACTORIAL.z(mN - r)).multiply(r).multiply(r + 2));
    }
    return sum.multiply2().divide(Functions.FACTORIAL.z(mN + 2)).divide(Functions.FACTORIAL.z(mN));
  }
}
