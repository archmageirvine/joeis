package irvine.oeis.a324;

/**
 * A324762 Number of maximal subsets of {2...n} containing no element whose prime indices all belong to the subset.
 * @author Gregory Morse
 */
public class A324762 extends A324736 {

  /** Construct the sequence. */
  public A324762() {
    super(1, Rule.NOT_ALL, true);
  }
}
