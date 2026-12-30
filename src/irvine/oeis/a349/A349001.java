package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.a026.A026375;
import irvine.oeis.transform.MobiusTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A349001 The number of Lyndon words of size n from an alphabet of 5 letters and 1st and 2nd letter of the alphabet with equal frequency in the words.
 * @author Gregory Morse
 */
public class A349001 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A349001() {
    super(0, new MobiusTransformSequence(0, new A026375(), 1, Z.ONE), (n, t) -> n == 0 ? t : t.divide(n));
  }
}
