package irvine.oeis.a281;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a193.A193138;

/**
 * A281877 Numbers that are a primitive sum of two squares in more than 2 ways.
 * @author Gregory Morse
 */
public class A281877 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A281877() {
    super(3, new A193138(), k -> k.compareTo(Z.TWO) > 0);
  }
}
