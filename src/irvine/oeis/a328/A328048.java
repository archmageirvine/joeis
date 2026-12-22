package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328048 a(n) = A001222(A328047(n)).
 * @author Gregory Morse
 */
public class A328048 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A328048() {
    super(1, new A328047(), Functions.BIG_OMEGA::z);
  }
}
