package irvine.oeis.a317;

/**
 * A317448 Number of permutations of [n] whose lengths of increasing runs are distinct factorial numbers.
 * @author Gregory Morse
 */
public class A317448 extends A317166 {

  /** Construct the sequence. */
  public A317448() {
    super(A317132::isFactorial);
  }
}
