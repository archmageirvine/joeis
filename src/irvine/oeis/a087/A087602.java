package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003500;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A087602 Primes occurring as larger side of Heronian triangle (sides are consecutive integers, area and inradius are integers).
 * @author Sean A. Irvine
 */
public class A087602 extends FilterSequence {

  /** Construct the sequence. */
  public A087602() {
    super(1, new SimpleTransformSequence(new A003500(), Z.ONE::add), PRIME);
  }
}
