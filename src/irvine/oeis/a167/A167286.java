package irvine.oeis.a167;

import irvine.oeis.a023.A023117;
import irvine.oeis.a060.A060006;

/**
 * A167286 Signature sequence of the smallest Pisot number (A060006).
 * @author Gregory Morse
 */
public class A167286 extends A023117 {

  /** Construct the sequence. */
  public A167286() {
    super(new A060006().getCR());
  }
}
