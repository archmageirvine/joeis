package irvine.oeis.a196;

import irvine.oeis.InverseSequence;
import irvine.oeis.a195.A195061;

/**
 * A196558 a(n) is the index of the first occurrence of n in A195061.
 * @author Georg Fischer
 */
public class A196558 extends InverseSequence {

  /** Construct the sequence. */
  public A196558() {
    super(1, 1, new A195061(), 2);
  }
}
