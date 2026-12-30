package irvine.oeis.a296;

import irvine.oeis.a000.A000079;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A296302 Number of aperiodic compositions of n with relatively prime parts. Number of compositions of n with relatively prime parts and relatively prime run-lengths.
 * @author Gregory Morse
 */
public class A296302 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A296302() {
    super(1, new MobiusTransformSequence(0, new A000079(), 0), 1);
    super.next(); // Omit the initial term at index zero.
  }
}
