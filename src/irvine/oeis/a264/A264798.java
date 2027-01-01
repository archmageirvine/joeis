package irvine.oeis.a264;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a094.A094728;

/**
 * A264798 Irregular triangle read by rows: odd-valued terms of A094728(n+1).
 * @author Gregory Morse
 */
public class A264798 extends FilterSequence {

  /** Construct the sequence. */
  public A264798() {
    super(0, new A094728(), Z::isOdd);
  }
}
