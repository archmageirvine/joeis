package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.a007.A007775;
import irvine.oeis.transform.RunLengthTransform;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A140378 Lengths of runs of consecutive primes and nonprimes in A007775.
 * @author Gregory Morse
 */
public class A140378 extends RunLengthTransform {

  /** Construct the sequence. */
  public A140378() {
    super(1, new SimpleTransformSequence(new A007775(), k -> k.isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
