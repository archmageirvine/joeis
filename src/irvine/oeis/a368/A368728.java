package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001358;
import irvine.oeis.closure.MultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A368728 Numbers whose prime indices are 1, prime, or semiprime.
 * @author Gregory Morse
 */
public class A368728 extends MultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A368728() {
    super(1, new SimpleTransformSequence(new UnionSequence(new A000040(), new A001358()).prepend(1), Functions.PRIME::z));
  }
}
