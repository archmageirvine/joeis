package irvine.oeis.a339;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A339013 Class number m containing n in a partitioning of the natural numbers into classes B_m by William J. Keith.
 * @author Gregory Morse
 */
public class A339013 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A339013() {
    super(1, new A339012(), k -> k.add(2));
  }
}
