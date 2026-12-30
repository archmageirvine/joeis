package irvine.oeis.a328;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A328320 Numbers for which A328311(n) = 1 + A051903(A003415(n)) - A051903(n) is zero (including 1 as the initial term).
 * @author Gregory Morse
 */
public class A328320 extends FilterSequence {

  /** Construct the sequence. */
  public A328320() {
    super(1, new A000027(), n -> n.isOne() || Jaguar.factor(n).maxExponent() == 1 + Jaguar.factor(Functions.ARD.z(n)).maxExponent());
  }
}
