package irvine.oeis.a115;

import irvine.oeis.gf.EgfSequence;

/**
 * A115276 Number of partitions of {1,...,n} into block sizes not a multiple of 4.
 *
 * E.g.f.: exp(sinh(x)+(cosh(x)-cos(x))/2)
 * @author Georg Fischer
 */
public class A115276 extends EgfSequence {

  /** Construct the sequence. */
  public A115276() {
    super(0, "exp((sinh(x)+((cosh(x)-cos(x))/2)))");
  }
}
