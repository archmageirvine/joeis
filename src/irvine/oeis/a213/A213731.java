package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.Combiner;

/**
 * A213731 a(n)=0 if n is in A055938, a(n)=1 if n is in A179016, otherwise (i.e., n is in A213717), a(n)=2.
 * @author Gregory Morse
 */
public class A213731 extends Combiner {

  /** Construct the sequence. */
  public A213731() {
    super(0, new A213719(), new A213714(), (t, k) -> k.isZero() ? t : Z.TWO.subtract(t));
  }
}
