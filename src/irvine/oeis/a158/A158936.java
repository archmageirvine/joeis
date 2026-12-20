package irvine.oeis.a158;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a188.A188948;
import irvine.oeis.a188.A188949;

/**
 * A158936 List of coprime pairs (x,y) such that x^2+y^2 = 13^n with 0&lt;=x&lt;y.
 * @author Gregory Morse
 */
public class A158936 extends InterleaveSequence {

  /** Construct the sequence. */
  public A158936() {
    super(0, new A188948(), new A188949());
  }
}
