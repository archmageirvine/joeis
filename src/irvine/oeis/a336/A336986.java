package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a096.A096234;

/**
 * A336986 Numbers that are not Colombian and not Bogot\u00e1.
 * @author Gregory Morse
 */
public class A336986 extends FilterSequence {

  /** Construct the sequence. */
  public A336986() {
    super(1, new ComplementSequence(1, Z.ONE, new A336826()), t -> A096234.generator(t.longValueExact()) >= 0);
  }
}
