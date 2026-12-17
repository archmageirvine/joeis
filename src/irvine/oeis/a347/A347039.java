package irvine.oeis.a347;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A347039 Times on the display of a 24-hour digital clock with 6 digits, rounded to full seconds, at which the hour and minute hands of an analog clock form a right angle. Terms with fewer than 6 digits are to be assumed filled with zeros to the left.
 * @author Georg Fischer
 */
public class A347039 extends FiniteSequence {

  /** Construct the sequence. */
  public A347039() {
    // The minute hand gains 11 revolutions in 43200 seconds.
    super(1, FINITE, IntStream.range(0, 44).map(k -> (10800 * (2 * k + 1) + 5) / 11).map(s -> 10000 * (s / 3600) + 100 * (s / 60 % 60) + s % 60).toArray());
  }
}
