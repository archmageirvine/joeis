package irvine.oeis.a082;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a000.A000045;
import irvine.oeis.a007.A007504;

/**
 * A082973 Fibonacci numbers which are of the form Sum{i=1..k} prime(i) for some k.
 * @author Georg Fischer
 */
public class A082973 extends IntersectionSequence {

  /** Construct the sequence. */
  public A082973() {
    super(0, new A000045(), new A007504().skip(1));
  }
}
