package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000961;
import irvine.oeis.closure.MultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A355743 Numbers whose prime indices are all prime-powers.
 * @author Gregory Morse
 */
public class A355743 extends MultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A355743() {
    super(1, new SimpleTransformSequence(new A000961().skip(), Functions.PRIME::z));
  }
}
