package irvine.oeis.a324;

/**
 * A324739 Number of subsets of {2...n} containing no element whose prime indices all belong to the subset.
 * @author Gregory Morse
 */
public class A324739 extends A324736 {

  /** Construct the sequence. */
  public A324739() {
    super(1, Rule.NOT_ALL, false);
  }
}
