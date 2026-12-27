package irvine.oeis.a402;

/**
 * A402178 Number of distinct values at x = 1 of polynomials obtained after n steps starting from P(x) = 1 and repeatedly applying either P -&gt; x*(x*P)' or P -&gt; P(0) + Integral_{t=0..x} ((P(t) - P(0))/t) dt.
 * @author Sean A. Irvine
 */
public class A402178 extends A402177 {

  @Override
  protected boolean atOne() {
    return true;
  }
}
