package irvine.oeis.a131;

import irvine.oeis.a000.A000108;
import irvine.oeis.a130.A130450;

/**
 * A131468 Sum of all n-digit Catalan numbers.
 * @author Gregory Morse
 */
public class A131468 extends A130450 {

  /** Construct the sequence. */
  public A131468() {
    super(new A000108());
  }
}
