package irvine.oeis.a213;

import irvine.oeis.a011.A011782;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A213722 a(n) = number of terms in A213717 whose magnitude is in range [(2^n)-1,(2^(n+1))-2] (or equally, in range [(2^n),(2^(n+1))-1]).
 * @author Gregory Morse
 */
public class A213722 extends PairTransformSequence {

  /** Construct the sequence. */
  public A213722() {
    super(0, new A011782(), new A213709(), (n, u, v) -> u.subtract(v));
  }
}
