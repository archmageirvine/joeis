package irvine.oeis.a307;

import irvine.factor.util.DedekindPsiPreimage;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005843;

/**
 * A307055 Even k such that psi(m) = k has no solution, where psi is the Dedekind psi function A001615.
 * @author Gregory Morse
 */
public class A307055 extends FilterSequence {

  /** Construct the sequence. */
  public A307055() {
    super(1, new A005843().skip(1), n -> !DedekindPsiPreimage.exists(n));
  }
}
