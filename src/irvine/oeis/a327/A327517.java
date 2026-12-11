package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327517 Number of factorizations of n that are empty or have at least two factors, all of which are &gt; 1 and pairwise coprime.
 * @author Gregory Morse
 */
public class A327517 extends LambdaSequence {

  /** Construct the sequence. */
  public A327517() {
    super(1, n -> n == 1 ? Z.ONE : Functions.BELL.z(Functions.OMEGA.i(n)).subtract(1));
  }
}
