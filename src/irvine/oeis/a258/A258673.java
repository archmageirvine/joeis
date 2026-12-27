package irvine.oeis.a258;

import irvine.oeis.base.MenageFixedSeat;

/**
 * A258673 A total of n married couples, including a mathematician M and his wife, are to be seated at the 2n chairs around a circular table, with no man seated next to his wife. After the ladies are seated at every other chair, M is the first man allowed to choose one of the remaining chairs. The sequence gives the number of ways of seating the other men, with no man seated next to his wife, if M chooses the chair that is 11 seats clockwise from his wife's chair.
 * @author Gregory Morse
 */
public class A258673 extends MenageFixedSeat {

  /** Construct the sequence. */
  public A258673() {
    super(5);
  }
}
