package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001358;
import irvine.oeis.closure.MultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A368729 Numbers whose prime indices are prime or semiprime. MM-numbers of labeled multigraphs with loops and half-loops without isolated (uncovered) nodes.
 * @author Gregory Morse
 */
public class A368729 extends MultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A368729() {
    super(1, new SimpleTransformSequence(new UnionSequence(new A000040(), new A001358()), Functions.PRIME::z));
  }
}
