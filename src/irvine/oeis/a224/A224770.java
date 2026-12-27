package irvine.oeis.a224;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a193.A193138;

/**
 * A224770 Numbers that are the primitive sum of two squares in exactly two ways.
 * @author Gregory Morse
 */
public class A224770 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A224770() {
    super(3, new A193138(), 2);
  }
}
