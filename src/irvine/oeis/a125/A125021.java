package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;

/**
 * A125021 Even numbers with a unique partition as the sum of 2 squares x^2 + y^2.
 * @author Gregory Morse
 */
public class A125021 extends FilterSequence {

  /** Construct the sequence. */
  public A125021() {
    super(1, new A125022(), Z::isEven);
  }
}
