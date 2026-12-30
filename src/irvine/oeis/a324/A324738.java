package irvine.oeis.a324;

/**
 * A324738 Number of subsets of {1...n} containing no element &gt; 1 whose prime indices all belong to the subset.
 * @author Gregory Morse
 */
public class A324738 extends A324736 {

  /** Construct the sequence. */
  public A324738() {
    super(0, Rule.NOT_ALL, false);
  }
}
