package irvine.oeis.a020;

import irvine.oeis.InverseSequence;

/**
 * A020948 Least k such that b(k) = n, where b( ) is sequence A020944.
 * @author Sean A. Irvine
 */
public class A020948 extends InverseSequence {

  /** Construct the sequence. */
  public A020948() {
    super(new A020944());
  }
}
