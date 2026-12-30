package irvine.oeis.a324;

/**
 * A324737 Number of subsets of {2...n} containing every element of {2...n} whose prime indices all belong to the subset.
 * @author Gregory Morse
 */
public class A324737 extends A324736 {

  /** Construct the sequence. */
  public A324737() {
    super(1, Rule.UP, false);
  }
}
