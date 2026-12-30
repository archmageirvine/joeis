package irvine.oeis.a218;

/**
 * A218778 A014486-codes for the Beanstalk-tree growing one natural number at time, starting from the tree of one internal node (1), with the "lesser numbers to the right side" construction.
 * @author Gregory Morse
 */
public class A218778 extends A218776 {

  /** Construct the sequence. */
  public A218778() {
    super(new A218614());
  }
}
