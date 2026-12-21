package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a023.A023201;

/**
 * A375091 First element p of sexy prime pairs (p,p+6) whose concatenation is also prime.
 * @author Gregory Morse
 */
public class A375091 extends FilterSequence {

  /** Construct the sequence. */
  public A375091() {
    super(1, new A023201(), p -> new Z(p.toString() + p.add(6)).isProbablePrime());
  }
}
