package irvine.oeis.a307;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a007.A007504;
import irvine.oeis.a014.A014285;

/**
 * A307414 Numbers k such that A014285(k) and A007504(k) are coprime.
 * @author Gregory Morse
 */
public class A307414 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A307414() {
    super(1, 1, new Combiner(new A014285(), new A007504().skip(1), Combiner.GCD), Z.ONE);
  }
}
