package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A284260 Greatest prime dividing n which is less than A020639(n)^2, where A020639(n) is the smallest prime dividing n, a(1) = 1.
 * @author Gregory Morse
 */
public class A284260 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A284260() {
    super(1, new A284255(), t -> Functions.GPF.z(t));
  }
}
