package irvine.oeis.a350;

import irvine.oeis.FibbinaryMotifs;
import irvine.oeis.LambdaSequence;

/**
 * A350148 Number of distinct (left- or right-handed, but not both) two-dimensional, Hilbert-style space-filling curve motifs on the 2n+1 X 2n+1 square subdivision, that, when recursively iterated using strict edge-replacement, create always self-avoiding paths formed of sub-square edges in the lattice.
 * @author Gregory Morse
 */
public class A350148 extends LambdaSequence {

  /** Construct the sequence. */
  public A350148() {
    super(0, n -> FibbinaryMotifs.count(Math.toIntExact(n)));
  }
}
