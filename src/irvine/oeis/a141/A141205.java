package irvine.oeis.a141;

/**
 * A141205 Let sequences X and Y consist of the least positive integers such that 2X+Y is the complement of X and X+Y is the complement of Y, starting with X(1)=1 and Y(1)=1; then this sequence equals 2X+Y, while X=A141204, Y=A141206 and X+Y=A141207.
 * @author Gregory Morse
 */
public class A141205 extends A141204 {

  /** Construct the sequence. */
  public A141205() {
    super((x, y) -> 2 * x + y);
  }
}
