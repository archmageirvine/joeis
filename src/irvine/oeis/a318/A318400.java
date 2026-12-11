package irvine.oeis.a318;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000079;
import irvine.oeis.closure.MultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A318400 Numbers whose prime indices are all powers of 2 (including 1).
 * @author Gregory Morse
 */
public class A318400 extends MultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A318400() {
    super(1, new SimpleTransformSequence(new A000079(), Functions.PRIME::z));
  }
}
