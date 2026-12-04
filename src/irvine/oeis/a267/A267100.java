package irvine.oeis.a267;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A267100 Self-inverse permutation of natural numbers: a(1) = 1, a(A080147(n)) = A080148(n), a(A080148(n)) = A080147(n).
 * A080147(n).
 * @author Gregory Morse
 */
public class A267100 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A267100() {
    super(1, new A267101(), Functions.PRIME_PI::z);
  }
}
