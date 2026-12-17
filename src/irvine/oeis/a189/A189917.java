package irvine.oeis.a189;

import java.time.Year;
import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A189917 Pattern of the 97 consecutive leap years in a 400 year cycle of the Gregorian calendar.
 * @author Georg Fischer
 */
public class A189917 extends FiniteSequence {

  /** Construct the sequence. */
  public A189917() {
    super(1, FINITE, IntStream.range(0, 400).filter(Year::isLeap).toArray());
  }
}
