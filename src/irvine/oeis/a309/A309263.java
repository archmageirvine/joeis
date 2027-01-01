package irvine.oeis.a309;

import irvine.oeis.FilterSequence;
import irvine.oeis.a140.A140110;

/**
 * A309263 Terms of A140110 that are not divisible by 6.
 * @author Gregory Morse
 */
public class A309263 extends FilterSequence {

  /** Construct the sequence. */
  public A309263() {
    super(1, new A140110(), n -> n.mod(6) != 0);
  }
}
