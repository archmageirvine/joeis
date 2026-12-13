package irvine.oeis.a328;

import irvine.oeis.FilterSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000079;
import irvine.oeis.a000.A000244;

/**
 * A328415 Numbers k such that (Z/mZ)* = C_2 X C_(2k) has exactly one solution, where (Z/mZ)* is the multiplicative group of integers modulo m.
 * @author Gregory Morse
 */
public class A328415 extends FilterSequence {

  /** Construct the sequence. */
  public A328415() {
    super(new UnionSequence(new A000079(), new A000244()), n -> A328412.solutions(n).size() == 1);
  }
}
