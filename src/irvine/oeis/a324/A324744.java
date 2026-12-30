package irvine.oeis.a324;

/**
 * A324744 Number of maximal subsets of {1...n} containing no element whose prime indices all belong to the subset.
 * @author Gregory Morse
 */
public class A324744 extends A324736 {

  /** Construct the sequence. */
  public A324744() {
    super(0, Rule.NOT_ALL, true);
  }
}
