package irvine.oeis.a340;

import irvine.oeis.UnionSequence;
import irvine.oeis.a006.A006450;
import irvine.oeis.a322.A322551;
import irvine.oeis.closure.DistinctMultiplicativeClosureSequence;

/**
 * A340019 MM-numbers of labeled graphs with half-loops, without isolated vertices.
 * @author Gregory Morse
 */
public class A340019 extends DistinctMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A340019() {
    super(new UnionSequence(new A006450(), new A322551()));
  }
}
