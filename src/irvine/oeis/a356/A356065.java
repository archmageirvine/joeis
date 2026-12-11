package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000961;
import irvine.oeis.closure.DistinctMultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A356065 Squarefree numbers whose prime indices are all prime-powers.
 * @author Gregory Morse
 */
public class A356065 extends DistinctMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A356065() {
    super(1, new SimpleTransformSequence(new A000961().skip(), Functions.PRIME::z));
  }
}
