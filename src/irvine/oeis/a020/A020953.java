package irvine.oeis.a020;

import irvine.oeis.InverseSequence;

/**
 * A020953 Least k such that A020951(k) = n.
 * @author Sean A. Irvine
 */
public class A020953 extends InverseSequence {

  /** Construct the sequence. */
  public A020953() {
    super(new A020951());
  }
}
