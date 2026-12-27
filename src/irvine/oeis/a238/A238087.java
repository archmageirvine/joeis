package irvine.oeis.a238;

import irvine.oeis.Combiner;
import irvine.oeis.a006.A006954;
import irvine.oeis.a129.A129779;

/**
 * A238087 A129779(n+2)/A006954(n).
 * @author Gregory Morse
 */
public class A238087 extends Combiner {

  /** Construct the sequence. */
  public A238087() {
    super(0, new A129779().skip(), new A006954(), DIVIDE);
  }
}
