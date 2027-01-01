package irvine.oeis.a348;

/**
 * A348215 a(n) is the sum of the iterated A348158 starting from n until a fixed point is reached.
 * @author Gregory Morse
 */
public class A348215 extends A348213 {

  /** Construct the sequence. */
  public A348215() {
    super(new A348158(), true);
  }
}
