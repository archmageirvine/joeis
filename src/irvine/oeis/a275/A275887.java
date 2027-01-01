package irvine.oeis.a275;

import irvine.oeis.transform.RunLengthTransform;

/**
 * A275887 Lengths of successive runs of identical terms in A275885.
 * @author Gregory Morse
 */
public class A275887 extends RunLengthTransform {

  /** Construct the sequence. */
  public A275887() {
    super(1, new A275885());
  }
}
