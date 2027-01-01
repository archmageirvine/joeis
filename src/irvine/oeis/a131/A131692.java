package irvine.oeis.a131;

import irvine.oeis.a001.A001006;
import irvine.oeis.a130.A130450;

/**
 * A131692 Sum of all n-digit Motzkin numbers.
 * @author Gregory Morse
 */
public class A131692 extends A130450 {

  /** Construct the sequence. */
  public A131692() {
    super(new A001006());
  }
}
