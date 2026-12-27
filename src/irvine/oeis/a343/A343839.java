package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A343839 Semi-one numbers: Positive integers k such that exactly half of the integers 1..k have a 1 in their decimal expansion.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A343839 extends FiniteSequence {

  /** Construct the sequence. */
  public A343839() {
    super(1, FINITE, new int[0]);
    // For k = q*10^7 + r, q >= 1, the block with prefix 1 contributes
    // no 1-free numbers. At most q*9^7 < k/2 numbers can be 1-free.
    int balance = 0;
    for (int k = 1; k < 10000000; ++k) {
      balance += (Functions.SYNDROME.i(k) & 2) == 0 ? 1 : -1;
      if (balance == 0) {
        add(Z.valueOf(k));
      }
    }
  }
}
