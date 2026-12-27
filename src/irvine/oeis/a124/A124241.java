package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a068.A068563;

/**
 * A124241 Terms of A068563 that are not terms of A124240.
 * @author Gregory Morse
 */
public class A124241 extends FilterSequence {

  /** Construct the sequence. */
  public A124241() {
    super(1, new A068563(), k -> !k.mod(Functions.CARMICHAEL_LAMBDA.z(k)).isZero());
  }
}
