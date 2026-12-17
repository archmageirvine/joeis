package irvine.oeis.a074;

import irvine.oeis.gf.EgfSequence;

/**
 * A074051 For each n there are uniquely determined numbers a(n) and b(n) and a polynomial p_n(x) such that for all integers m we have Sum_{i=1..m}i^n(i+1)! = a(n)*Sum_{i=1..m} (i+1)! + p_n(m)*(m+2)! + b(n). The sequence b(n) is A074052.
 *
 * E.g.f.: exp(1 - 2*x - exp(-x))
 * @author Georg Fischer
 */
public class A074051 extends EgfSequence {

  /** Construct the sequence. */
  public A074051() {
    super(0, "exp(((1-(2*x))-exp((-x))))");
  }
}
