package irvine.oeis.a391;

import irvine.math.group.RealQuadraticClassNumber;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A391421 Discriminants of real quadratic fields with form class number 3.
 * @author Gregory Morse
 */
public class A391421 extends FilterSequence {

  /** Construct the sequence. */
  public A391421() {
    // By genus theory an odd narrow class number requires one prime
    // discriminant. The positive exception 8 has narrow class number 1.
    super(1, new A000040(), p -> p.mod(4) == 1 && RealQuadraticClassNumber.count(p.intValueExact(), true) == 3);
  }
}
