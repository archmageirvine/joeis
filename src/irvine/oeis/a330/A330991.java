package irvine.oeis.a330;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001055;

/**
 * A330991 Positive integers whose number of factorizations into factors &gt; 1 (A001055) is a prime number (A000040).
 * @author Gregory Morse
 */
public class A330991 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A330991() {
    super(1, 1, new A001055(), t -> t.isProbablePrime());
  }
}
