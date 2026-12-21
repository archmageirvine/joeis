package irvine.oeis.a141;

/**
 * A141742 Starting from the 1 in the first line of triangle A141728 choose one of the three digits below it. Repeat down to the other rows. Sequence gives the numbers in base 10 expressed by the collected digits that cannot be reached following any possible path.
 * @author Gregory Morse
 */
public class A141742 extends A141741 {

  /** Construct the sequence. */
  public A141742() {
    super(new A141734());
  }
}
