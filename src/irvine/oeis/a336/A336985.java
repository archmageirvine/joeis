package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a096.A096234;

/**
 * A336985 Colombian numbers that are not Bogot\u00e1 numbers.
 * @author Gregory Morse
 */
public class A336985 extends FilterSequence {

  /** Construct the sequence. */
  public A336985() {
    super(1, new ComplementSequence(1, Z.ONE, new A336826()), t -> A096234.generator(t.longValueExact()) < 0);
  }
}
